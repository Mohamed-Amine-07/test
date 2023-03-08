import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IRecipientSiren, NewRecipientSiren } from '../recipient-siren.model';

export type PartialUpdateRecipientSiren = Partial<IRecipientSiren> & Pick<IRecipientSiren, 'id'>;

type RestOf<T extends IRecipientSiren | NewRecipientSiren> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestRecipientSiren = RestOf<IRecipientSiren>;

export type NewRestRecipientSiren = RestOf<NewRecipientSiren>;

export type PartialUpdateRestRecipientSiren = RestOf<PartialUpdateRecipientSiren>;

export type EntityResponseType = HttpResponse<IRecipientSiren>;
export type EntityArrayResponseType = HttpResponse<IRecipientSiren[]>;

@Injectable({ providedIn: 'root' })
export class RecipientSirenService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/recipient-sirens');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(recipientSiren: NewRecipientSiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiren);
    return this.http
      .post<RestRecipientSiren>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(recipientSiren: IRecipientSiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiren);
    return this.http
      .put<RestRecipientSiren>(`${this.resourceUrl}/${this.getRecipientSirenIdentifier(recipientSiren)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(recipientSiren: PartialUpdateRecipientSiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(recipientSiren);
    return this.http
      .patch<RestRecipientSiren>(`${this.resourceUrl}/${this.getRecipientSirenIdentifier(recipientSiren)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestRecipientSiren>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestRecipientSiren[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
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

  protected convertDateFromClient<T extends IRecipientSiren | NewRecipientSiren | PartialUpdateRecipientSiren>(
    recipientSiren: T
  ): RestOf<T> {
    return {
      ...recipientSiren,
      modificationDate: recipientSiren.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restRecipientSiren: RestRecipientSiren): IRecipientSiren {
    return {
      ...restRecipientSiren,
      modificationDate: restRecipientSiren.modificationDate ? dayjs(restRecipientSiren.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestRecipientSiren>): HttpResponse<IRecipientSiren> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestRecipientSiren[]>): HttpResponse<IRecipientSiren[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
