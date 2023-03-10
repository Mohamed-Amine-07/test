import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientRoutingCode, NewRecipientRoutingCode } from '../recipient-routing-code.model';

export type PartialUpdateRecipientRoutingCode = Partial<IRecipientRoutingCode> & Pick<IRecipientRoutingCode, 'id'>;

export type EntityResponseType = HttpResponse<IRecipientRoutingCode>;
export type EntityArrayResponseType = HttpResponse<IRecipientRoutingCode[]>;

@Injectable({ providedIn: 'root' })
export class RecipientRoutingCodeService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-routing-codes');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientRoutingCode: NewRecipientRoutingCode): Observable<EntityResponseType> {
    return this.http.post<IRecipientRoutingCode>(this.resourceUrl, recipientRoutingCode, { observe: 'response' });
  }

  update(recipientRoutingCode: IRecipientRoutingCode): Observable<EntityResponseType> {
    return this.http.put<IRecipientRoutingCode>(
      `${this.resourceUrl}/${this.getRecipientRoutingCodeIdentifier(recipientRoutingCode)}`,
      recipientRoutingCode,
      { observe: 'response' }
    );
  }

  partialUpdate(recipientRoutingCode: PartialUpdateRecipientRoutingCode): Observable<EntityResponseType> {
    return this.http.patch<IRecipientRoutingCode>(
      `${this.resourceUrl}/${this.getRecipientRoutingCodeIdentifier(recipientRoutingCode)}`,
      recipientRoutingCode,
      { observe: 'response' }
    );
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IRecipientRoutingCode>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IRecipientRoutingCode[]>(this.resourceUrl, { params: options, observe: 'response' });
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
}
