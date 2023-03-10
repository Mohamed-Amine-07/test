import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientSiret, NewRecipientSiret } from '../recipient-siret.model';

export type PartialUpdateRecipientSiret = Partial<IRecipientSiret> & Pick<IRecipientSiret, 'id'>;

export type EntityResponseType = HttpResponse<IRecipientSiret>;
export type EntityArrayResponseType = HttpResponse<IRecipientSiret[]>;

@Injectable({ providedIn: 'root' })
export class RecipientSiretService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-sirets');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientSiret: NewRecipientSiret): Observable<EntityResponseType> {
    return this.http.post<IRecipientSiret>(this.resourceUrl, recipientSiret, { observe: 'response' });
  }

  update(recipientSiret: IRecipientSiret): Observable<EntityResponseType> {
    return this.http.put<IRecipientSiret>(`${this.resourceUrl}/${this.getRecipientSiretIdentifier(recipientSiret)}`, recipientSiret, {
      observe: 'response',
    });
  }

  partialUpdate(recipientSiret: PartialUpdateRecipientSiret): Observable<EntityResponseType> {
    return this.http.patch<IRecipientSiret>(`${this.resourceUrl}/${this.getRecipientSiretIdentifier(recipientSiret)}`, recipientSiret, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IRecipientSiret>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IRecipientSiret[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getRecipientSiretIdentifier(recipientSiret: Pick<IRecipientSiret, 'id'>): number {
    return recipientSiret.id;
  }

  compareRecipientSiret(o1: Pick<IRecipientSiret, 'id'> | null, o2: Pick<IRecipientSiret, 'id'> | null): boolean {
    return o1 && o2 ? this.getRecipientSiretIdentifier(o1) === this.getRecipientSiretIdentifier(o2) : o1 === o2;
  }

  addRecipientSiretToCollectionIfMissing<Type extends Pick<IRecipientSiret, 'id'>>(
    recipientSiretCollection: Type[],
    ...recipientSiretsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const recipientSirets: Type[] = recipientSiretsToCheck.filter(isPresent);
    if (recipientSirets.length > 0) {
      const recipientSiretCollectionIdentifiers = recipientSiretCollection.map(
        recipientSiretItem => this.getRecipientSiretIdentifier(recipientSiretItem)!
      );
      const recipientSiretsToAdd = recipientSirets.filter(recipientSiretItem => {
        const recipientSiretIdentifier = this.getRecipientSiretIdentifier(recipientSiretItem);
        if (recipientSiretCollectionIdentifiers.includes(recipientSiretIdentifier)) {
          return false;
        }
        recipientSiretCollectionIdentifiers.push(recipientSiretIdentifier);
        return true;
      });
      return [...recipientSiretsToAdd, ...recipientSiretCollection];
    }
    return recipientSiretCollection;
  }
}
