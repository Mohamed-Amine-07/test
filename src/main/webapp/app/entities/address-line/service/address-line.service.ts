import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IAddressLine, NewAddressLine } from '../address-line.model';

export type PartialUpdateAddressLine = Partial<IAddressLine> & Pick<IAddressLine, 'id'>;

type RestOf<T extends IAddressLine | NewAddressLine> = Omit<
  T,
  'applicationDate' | 'platformPeriodStart' | 'platformPeriodEnd' | 'modificationDate'
> & {
  applicationDate?: string | null;
  platformPeriodStart?: string | null;
  platformPeriodEnd?: string | null;
  modificationDate?: string | null;
};

export type RestAddressLine = RestOf<IAddressLine>;

export type NewRestAddressLine = RestOf<NewAddressLine>;

export type PartialUpdateRestAddressLine = RestOf<PartialUpdateAddressLine>;

export type EntityResponseType = HttpResponse<IAddressLine>;
export type EntityArrayResponseType = HttpResponse<IAddressLine[]>;

@Injectable({ providedIn: 'root' })
export class AddressLineService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/address-lines');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(addressLine: NewAddressLine): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(addressLine);
    return this.http
      .post<RestAddressLine>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(addressLine: IAddressLine): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(addressLine);
    return this.http
      .put<RestAddressLine>(`${this.resourceUrl}/${this.getAddressLineIdentifier(addressLine)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(addressLine: PartialUpdateAddressLine): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(addressLine);
    return this.http
      .patch<RestAddressLine>(`${this.resourceUrl}/${this.getAddressLineIdentifier(addressLine)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestAddressLine>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestAddressLine[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getAddressLineIdentifier(addressLine: Pick<IAddressLine, 'id'>): number {
    return addressLine.id;
  }

  compareAddressLine(o1: Pick<IAddressLine, 'id'> | null, o2: Pick<IAddressLine, 'id'> | null): boolean {
    return o1 && o2 ? this.getAddressLineIdentifier(o1) === this.getAddressLineIdentifier(o2) : o1 === o2;
  }

  addAddressLineToCollectionIfMissing<Type extends Pick<IAddressLine, 'id'>>(
    addressLineCollection: Type[],
    ...addressLinesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const addressLines: Type[] = addressLinesToCheck.filter(isPresent);
    if (addressLines.length > 0) {
      const addressLineCollectionIdentifiers = addressLineCollection.map(
        addressLineItem => this.getAddressLineIdentifier(addressLineItem)!
      );
      const addressLinesToAdd = addressLines.filter(addressLineItem => {
        const addressLineIdentifier = this.getAddressLineIdentifier(addressLineItem);
        if (addressLineCollectionIdentifiers.includes(addressLineIdentifier)) {
          return false;
        }
        addressLineCollectionIdentifiers.push(addressLineIdentifier);
        return true;
      });
      return [...addressLinesToAdd, ...addressLineCollection];
    }
    return addressLineCollection;
  }

  protected convertDateFromClient<T extends IAddressLine | NewAddressLine | PartialUpdateAddressLine>(addressLine: T): RestOf<T> {
    return {
      ...addressLine,
      applicationDate: addressLine.applicationDate?.toJSON() ?? null,
      platformPeriodStart: addressLine.platformPeriodStart?.toJSON() ?? null,
      platformPeriodEnd: addressLine.platformPeriodEnd?.toJSON() ?? null,
      modificationDate: addressLine.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restAddressLine: RestAddressLine): IAddressLine {
    return {
      ...restAddressLine,
      applicationDate: restAddressLine.applicationDate ? dayjs(restAddressLine.applicationDate) : undefined,
      platformPeriodStart: restAddressLine.platformPeriodStart ? dayjs(restAddressLine.platformPeriodStart) : undefined,
      platformPeriodEnd: restAddressLine.platformPeriodEnd ? dayjs(restAddressLine.platformPeriodEnd) : undefined,
      modificationDate: restAddressLine.modificationDate ? dayjs(restAddressLine.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestAddressLine>): HttpResponse<IAddressLine> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestAddressLine[]>): HttpResponse<IAddressLine[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
