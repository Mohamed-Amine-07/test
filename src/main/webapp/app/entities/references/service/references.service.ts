import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IReferences, NewReferences } from '../references.model';

export type PartialUpdateReferences = Partial<IReferences> & Pick<IReferences, 'id'>;

type RestOf<T extends IReferences | NewReferences> = Omit<T, 'dateDebutValidite' | 'dateFinValidite'> & {
  dateDebutValidite?: string | null;
  dateFinValidite?: string | null;
};

export type RestReferences = RestOf<IReferences>;

export type NewRestReferences = RestOf<NewReferences>;

export type PartialUpdateRestReferences = RestOf<PartialUpdateReferences>;

export type EntityResponseType = HttpResponse<IReferences>;
export type EntityArrayResponseType = HttpResponse<IReferences[]>;

@Injectable({ providedIn: 'root' })
export class ReferencesService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/references');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(references: NewReferences): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(references);
    return this.http
      .post<RestReferences>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(references: IReferences): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(references);
    return this.http
      .put<RestReferences>(`${this.resourceUrl}/${this.getReferencesIdentifier(references)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(references: PartialUpdateReferences): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(references);
    return this.http
      .patch<RestReferences>(`${this.resourceUrl}/${this.getReferencesIdentifier(references)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestReferences>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    console.log(options);
    return this.http
      .get<RestReferences[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getReferencesIdentifier(references: Pick<IReferences, 'id'>): number {
    return references.id;
  }

  compareReferences(o1: Pick<IReferences, 'id'> | null, o2: Pick<IReferences, 'id'> | null): boolean {
    return o1 && o2 ? this.getReferencesIdentifier(o1) === this.getReferencesIdentifier(o2) : o1 === o2;
  }

  addReferencesToCollectionIfMissing<Type extends Pick<IReferences, 'id'>>(
    referencesCollection: Type[],
    ...referencesToCheck: (Type | null | undefined)[]
  ): Type[] {
    const references: Type[] = referencesToCheck.filter(isPresent);
    if (references.length > 0) {
      const referencesCollectionIdentifiers = referencesCollection.map(referencesItem => this.getReferencesIdentifier(referencesItem)!);
      const referencesToAdd = references.filter(referencesItem => {
        const referencesIdentifier = this.getReferencesIdentifier(referencesItem);
        if (referencesCollectionIdentifiers.includes(referencesIdentifier)) {
          return false;
        }
        referencesCollectionIdentifiers.push(referencesIdentifier);
        return true;
      });
      return [...referencesToAdd, ...referencesCollection];
    }
    return referencesCollection;
  }

  protected convertDateFromClient<T extends IReferences | NewReferences | PartialUpdateReferences>(references: T): RestOf<T> {
    return {
      ...references,
      dateDebutValidite: references.dateDebutValidite?.toJSON() ?? null,
      dateFinValidite: references.dateFinValidite?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restReferences: RestReferences): IReferences {
    return {
      ...restReferences,
      dateDebutValidite: restReferences.dateDebutValidite ? dayjs(restReferences.dateDebutValidite) : undefined,
      dateFinValidite: restReferences.dateFinValidite ? dayjs(restReferences.dateFinValidite) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestReferences>): HttpResponse<IReferences> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestReferences[]>): HttpResponse<IReferences[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
