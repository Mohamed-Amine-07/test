import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientSiren, NewRecipientSiren } from '../recipient-siren.model';

export type PartialUpdateRecipientSiren = Partial<IRecipientSiren> & Pick<IRecipientSiren, 'id'>;

export type EntityResponseType = HttpResponse<IRecipientSiren>;
export type EntityArrayResponseType = HttpResponse<IRecipientSiren[]>;

@Injectable({ providedIn: 'root' })
export class RecipientSirenService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-sirens');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientSiren: NewRecipientSiren): Observable<EntityResponseType> {
    return this.http.post<IRecipientSiren>(this.resourceUrl, recipientSiren, { observe: 'response' });
  }

  update(recipientSiren: IRecipientSiren): Observable<EntityResponseType> {
    return this.http.put<IRecipientSiren>(`${this.resourceUrl}/${this.getRecipientSirenIdentifier(recipientSiren)}`, recipientSiren, {
      observe: 'response',
    });
  }

  partialUpdate(recipientSiren: PartialUpdateRecipientSiren): Observable<EntityResponseType> {
    return this.http.patch<IRecipientSiren>(`${this.resourceUrl}/${this.getRecipientSirenIdentifier(recipientSiren)}`, recipientSiren, {
      observe: 'response',
    });
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http.get<IRecipientSiren>(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http.get<IRecipientSiren[]>(this.resourceUrl, { params: options, observe: 'response' });
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getRecipientSirenIdentifier(recipientSiren: Pick<IRecipientSiren, 'id'>): number {
    return recipientSiren.id;
  }

  compareRecipientSiren(o1: Pick<IRecipientSiren, 'id'> | null, o2: Pick<IRecipientSiren, 'id'> | null): boolean {
    return o1 && o2 ? this.getRecipientSirenIdentifier(o1) === this.getRecipientSirenIdentifier(o2) : o1 === o2;
  }

  addRecipientSirenToCollectionIfMissing<Type extends Pick<IRecipientSiren, 'id'>>(
    recipientSirenCollection: Type[],
    ...recipientSirensToCheck: (Type | null | undefined)[]
  ): Type[] {
    const recipientSirens: Type[] = recipientSirensToCheck.filter(isPresent);
    if (recipientSirens.length > 0) {
      const recipientSirenCollectionIdentifiers = recipientSirenCollection.map(
        recipientSirenItem => this.getRecipientSirenIdentifier(recipientSirenItem)!
      );
      const recipientSirensToAdd = recipientSirens.filter(recipientSirenItem => {
        const recipientSirenIdentifier = this.getRecipientSirenIdentifier(recipientSirenItem);
        if (recipientSirenCollectionIdentifiers.includes(recipientSirenIdentifier)) {
          return false;
        }
        recipientSirenCollectionIdentifiers.push(recipientSirenIdentifier);
        return true;
      });
      return [...recipientSirensToAdd, ...recipientSirenCollection];
    }
    return recipientSirenCollection;
  }
}
