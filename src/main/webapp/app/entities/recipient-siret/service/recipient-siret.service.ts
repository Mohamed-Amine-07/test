import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientSiret, NewRecipientSiret } from '../recipient-siret.model';

export type PartialUpdateRecipientSiret = Partial<IRecipientSiret> & Pick<IRecipientSiret, 'id'>;

type RestOf<T extends IRecipientSiret | NewRecipientSiret> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestRecipientSiret = RestOf<IRecipientSiret>;

export type NewRestRecipientSiret = RestOf<NewRecipientSiret>;

export type PartialUpdateRestRecipientSiret = RestOf<PartialUpdateRecipientSiret>;

export type EntityResponseType = HttpResponse<IRecipientSiret>;
export type EntityArrayResponseType = HttpResponse<IRecipientSiret[]>;

@Injectable({ providedIn: 'root' })
export class RecipientSiretService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-sirets');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientSiret: NewRecipientSiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiret);
    return this.http
      .post<RestRecipientSiret>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(recipientSiret: IRecipientSiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiret);
    return this.http
      .put<RestRecipientSiret>(`${this.resourceUrl}/${this.getRecipientSiretIdentifier(recipientSiret)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(recipientSiret: PartialUpdateRecipientSiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiret);
    return this.http
      .patch<RestRecipientSiret>(`${this.resourceUrl}/${this.getRecipientSiretIdentifier(recipientSiret)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestRecipientSiret>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRecipientSiret[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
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

  protected convertDateFromClient<T extends IRecipientSiret | NewRecipientSiret | PartialUpdateRecipientSiret>(
    recipientSiret: T
  ): RestOf<T> {
    return {
      ...recipientSiret,
      modificationDate: recipientSiret.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restRecipientSiret: RestRecipientSiret): IRecipientSiret {
    return {
      ...restRecipientSiret,
      modificationDate: restRecipientSiret.modificationDate ? dayjs(restRecipientSiret.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestRecipientSiret>): HttpResponse<IRecipientSiret> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestRecipientSiret[]>): HttpResponse<IRecipientSiret[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
