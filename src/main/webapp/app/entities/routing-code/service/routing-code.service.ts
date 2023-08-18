import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRoutingCode, NewRoutingCode } from '../routing-code.model';

export type PartialUpdateRoutingCode = Partial<IRoutingCode> & Pick<IRoutingCode, 'id'>;

type RestOf<T extends IRoutingCode | NewRoutingCode> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestRoutingCode = RestOf<IRoutingCode>;

export type NewRestRoutingCode = RestOf<NewRoutingCode>;

export type PartialUpdateRestRoutingCode = RestOf<PartialUpdateRoutingCode>;

export type EntityResponseType = HttpResponse<IRoutingCode>;
export type EntityArrayResponseType = HttpResponse<IRoutingCode[]>;

@Injectable({ providedIn: 'root' })
export class RoutingCodeService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/routing-codes');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(routingCode: NewRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(routingCode);
    return this.http
      .post<RestRoutingCode>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(routingCode: IRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(routingCode);
    return this.http
      .put<RestRoutingCode>(`${this.resourceUrl}/${this.getRoutingCodeIdentifier(routingCode)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(routingCode: PartialUpdateRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(routingCode);
    return this.http
      .patch<RestRoutingCode>(`${this.resourceUrl}/${this.getRoutingCodeIdentifier(routingCode)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestRoutingCode>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRoutingCode[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getRoutingCodeIdentifier(routingCode: Pick<IRoutingCode, 'id'>): number {
    return routingCode.id;
  }

  compareRoutingCode(o1: Pick<IRoutingCode, 'id'> | null, o2: Pick<IRoutingCode, 'id'> | null): boolean {
    return o1 && o2 ? this.getRoutingCodeIdentifier(o1) === this.getRoutingCodeIdentifier(o2) : o1 === o2;
  }

  addRoutingCodeToCollectionIfMissing<Type extends Pick<IRoutingCode, 'id'>>(
    routingCodeCollection: Type[],
    ...routingCodesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const routingCodes: Type[] = routingCodesToCheck.filter(isPresent);
    if (routingCodes.length > 0) {
      const routingCodeCollectionIdentifiers = routingCodeCollection.map(
        routingCodeItem => this.getRoutingCodeIdentifier(routingCodeItem)!
      );
      const routingCodesToAdd = routingCodes.filter(routingCodeItem => {
        const routingCodeIdentifier = this.getRoutingCodeIdentifier(routingCodeItem);
        if (routingCodeCollectionIdentifiers.includes(routingCodeIdentifier)) {
          return false;
        }
        routingCodeCollectionIdentifiers.push(routingCodeIdentifier);
        return true;
      });
      return [...routingCodesToAdd, ...routingCodeCollection];
    }
    return routingCodeCollection;
  }

  protected convertDateFromClient<T extends IRoutingCode | NewRoutingCode | PartialUpdateRoutingCode>(routingCode: T): RestOf<T> {
    return {
      ...routingCode,
      modificationDate: routingCode.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restRoutingCode: RestRoutingCode): IRoutingCode {
    return {
      ...restRoutingCode,
      modificationDate: restRoutingCode.modificationDate ? dayjs(restRoutingCode.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestRoutingCode>): HttpResponse<IRoutingCode> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestRoutingCode[]>): HttpResponse<IRoutingCode[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
