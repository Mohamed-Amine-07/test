import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ISiret, NewSiret } from '../siret.model';

export type PartialUpdateSiret = Partial<ISiret> & Pick<ISiret, 'id'>;

type RestOf<T extends ISiret | NewSiret> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestSiret = RestOf<ISiret>;

export type NewRestSiret = RestOf<NewSiret>;

export type PartialUpdateRestSiret = RestOf<PartialUpdateSiret>;

export type EntityResponseType = HttpResponse<ISiret>;
export type EntityArrayResponseType = HttpResponse<ISiret[]>;

@Injectable({ providedIn: 'root' })
export class SiretService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/sirets');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(siret: NewSiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siret);
    return this.http.post<RestSiret>(this.resourceUrl, copy, { observe: 'response' }).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(siret: ISiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siret);
    return this.http
      .put<RestSiret>(`${this.resourceUrl}/${this.getSiretIdentifier(siret)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(siret: PartialUpdateSiret): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siret);
    return this.http
      .patch<RestSiret>(`${this.resourceUrl}/${this.getSiretIdentifier(siret)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestSiret>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestSiret[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getSiretIdentifier(siret: Pick<ISiret, 'id'>): number {
    return siret.id;
  }

  compareSiret(o1: Pick<ISiret, 'id'> | null, o2: Pick<ISiret, 'id'> | null): boolean {
    return o1 && o2 ? this.getSiretIdentifier(o1) === this.getSiretIdentifier(o2) : o1 === o2;
  }

  addSiretToCollectionIfMissing<Type extends Pick<ISiret, 'id'>>(
    siretCollection: Type[],
    ...siretsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const sirets: Type[] = siretsToCheck.filter(isPresent);
    if (sirets.length > 0) {
      const siretCollectionIdentifiers = siretCollection.map(siretItem => this.getSiretIdentifier(siretItem)!);
      const siretsToAdd = sirets.filter(siretItem => {
        const siretIdentifier = this.getSiretIdentifier(siretItem);
        if (siretCollectionIdentifiers.includes(siretIdentifier)) {
          return false;
        }
        siretCollectionIdentifiers.push(siretIdentifier);
        return true;
      });
      return [...siretsToAdd, ...siretCollection];
    }
    return siretCollection;
  }

  protected convertDateFromClient<T extends ISiret | NewSiret | PartialUpdateSiret>(siret: T): RestOf<T> {
    return {
      ...siret,
      modificationDate: siret.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restSiret: RestSiret): ISiret {
    return {
      ...restSiret,
      modificationDate: restSiret.modificationDate ? dayjs(restSiret.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestSiret>): HttpResponse<ISiret> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestSiret[]>): HttpResponse<ISiret[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
