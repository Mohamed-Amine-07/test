import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { ISiren, NewSiren } from '../siren.model';

export type PartialUpdateSiren = Partial<ISiren> & Pick<ISiren, 'id'>;

type RestOf<T extends ISiren | NewSiren> = Omit<T, 'modificationDate'> & {
  modificationDate?: string | null;
};

export type RestSiren = RestOf<ISiren>;

export type NewRestSiren = RestOf<NewSiren>;

export type PartialUpdateRestSiren = RestOf<PartialUpdateSiren>;

export type EntityResponseType = HttpResponse<ISiren>;
export type EntityArrayResponseType = HttpResponse<ISiren[]>;

@Injectable({ providedIn: 'root' })
export class SirenService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/sirens');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(siren: NewSiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siren);
    return this.http.post<RestSiren>(this.resourceUrl, copy, { observe: 'response' }).pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(siren: ISiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siren);
    return this.http
      .put<RestSiren>(`${this.resourceUrl}/${this.getSirenIdentifier(siren)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(siren: PartialUpdateSiren): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(siren);
    return this.http
      .patch<RestSiren>(`${this.resourceUrl}/${this.getSirenIdentifier(siren)}`, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestSiren>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestSiren[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getSirenIdentifier(siren: Pick<ISiren, 'id'>): number {
    return siren.id;
  }

  compareSiren(o1: Pick<ISiren, 'id'> | null, o2: Pick<ISiren, 'id'> | null): boolean {
    return o1 && o2 ? this.getSirenIdentifier(o1) === this.getSirenIdentifier(o2) : o1 === o2;
  }

  addSirenToCollectionIfMissing<Type extends Pick<ISiren, 'id'>>(
    sirenCollection: Type[],
    ...sirensToCheck: (Type | null | undefined)[]
  ): Type[] {
    const sirens: Type[] = sirensToCheck.filter(isPresent);
    if (sirens.length > 0) {
      const sirenCollectionIdentifiers = sirenCollection.map(sirenItem => this.getSirenIdentifier(sirenItem)!);
      const sirensToAdd = sirens.filter(sirenItem => {
        const sirenIdentifier = this.getSirenIdentifier(sirenItem);
        if (sirenCollectionIdentifiers.includes(sirenIdentifier)) {
          return false;
        }
        sirenCollectionIdentifiers.push(sirenIdentifier);
        return true;
      });
      return [...sirensToAdd, ...sirenCollection];
    }
    return sirenCollection;
  }

  protected convertDateFromClient<T extends ISiren | NewSiren | PartialUpdateSiren>(siren: T): RestOf<T> {
    return {
      ...siren,
      modificationDate: siren.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restSiren: RestSiren): ISiren {
    return {
      ...restSiren,
      modificationDate: restSiren.modificationDate ? dayjs(restSiren.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestSiren>): HttpResponse<ISiren> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestSiren[]>): HttpResponse<ISiren[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
