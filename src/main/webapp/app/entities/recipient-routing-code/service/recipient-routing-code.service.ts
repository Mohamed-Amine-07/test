import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientRoutingCode, NewRecipientRoutingCode } from '../recipient-routing-code.model';

export type PartialUpdateRecipientRoutingCode = Partial<IRecipientRoutingCode> & Pick<IRecipientRoutingCode, 'id'>;

type RestOf<T extends IRecipientRoutingCode | NewRecipientRoutingCode> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestRecipientRoutingCode = RestOf<IRecipientRoutingCode>;

export type NewRestRecipientRoutingCode = RestOf<NewRecipientRoutingCode>;

export type PartialUpdateRestRecipientRoutingCode = RestOf<PartialUpdateRecipientRoutingCode>;

export type EntityResponseType = HttpResponse<IRecipientRoutingCode>;
export type EntityArrayResponseType = HttpResponse<IRecipientRoutingCode[]>;

@Injectable({ providedIn: 'root' })
export class RecipientRoutingCodeService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-routing-codes');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientRoutingCode: NewRecipientRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientRoutingCode);
    return this.http
      .post<RestRecipientRoutingCode>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(recipientRoutingCode: IRecipientRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientRoutingCode);
    return this.http
      .put<RestRecipientRoutingCode>(`${this.resourceUrl}/${this.getRecipientRoutingCodeIdentifier(recipientRoutingCode)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(recipientRoutingCode: PartialUpdateRecipientRoutingCode): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientRoutingCode);
    return this.http
      .patch<RestRecipientRoutingCode>(`${this.resourceUrl}/${this.getRecipientRoutingCodeIdentifier(recipientRoutingCode)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestRecipientRoutingCode>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRecipientRoutingCode[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getRecipientRoutingCodeIdentifier(recipientRoutingCode: Pick<IRecipientRoutingCode, 'id'>): number {
    return recipientRoutingCode.id;
  }

  compareRecipientRoutingCode(o1: Pick<IRecipientRoutingCode, 'id'> | null, o2: Pick<IRecipientRoutingCode, 'id'> | null): boolean {
    return o1 && o2 ? this.getRecipientRoutingCodeIdentifier(o1) === this.getRecipientRoutingCodeIdentifier(o2) : o1 === o2;
  }

  addRecipientRoutingCodeToCollectionIfMissing<Type extends Pick<IRecipientRoutingCode, 'id'>>(
    recipientRoutingCodeCollection: Type[],
    ...recipientRoutingCodesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const recipientRoutingCodes: Type[] = recipientRoutingCodesToCheck.filter(isPresent);
    if (recipientRoutingCodes.length > 0) {
      const recipientRoutingCodeCollectionIdentifiers = recipientRoutingCodeCollection.map(
        recipientRoutingCodeItem => this.getRecipientRoutingCodeIdentifier(recipientRoutingCodeItem)!
      );
      const recipientRoutingCodesToAdd = recipientRoutingCodes.filter(recipientRoutingCodeItem => {
        const recipientRoutingCodeIdentifier = this.getRecipientRoutingCodeIdentifier(recipientRoutingCodeItem);
        if (recipientRoutingCodeCollectionIdentifiers.includes(recipientRoutingCodeIdentifier)) {
          return false;
        }
        recipientRoutingCodeCollectionIdentifiers.push(recipientRoutingCodeIdentifier);
        return true;
      });
      return [...recipientRoutingCodesToAdd, ...recipientRoutingCodeCollection];
    }
    return recipientRoutingCodeCollection;
  }

  protected convertDateFromClient<T extends IRecipientRoutingCode | NewRecipientRoutingCode | PartialUpdateRecipientRoutingCode>(
    recipientRoutingCode: T
  ): RestOf<T> {
    return {
      ...recipientRoutingCode,
      modificationDate: recipientRoutingCode.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restRecipientRoutingCode: RestRecipientRoutingCode): IRecipientRoutingCode {
    return {
      ...restRecipientRoutingCode,
      modificationDate: restRecipientRoutingCode.modificationDate ? dayjs(restRecipientRoutingCode.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestRecipientRoutingCode>): HttpResponse<IRecipientRoutingCode> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestRecipientRoutingCode[]>): HttpResponse<IRecipientRoutingCode[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
