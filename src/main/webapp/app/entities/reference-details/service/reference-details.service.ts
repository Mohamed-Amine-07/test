import { Injectable } from '@angular/core';
import { HttpClient, HttpResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { map } from 'rxjs/operators';
import dayjs from 'dayjs/esm';

import { isPresent } from 'app/core/util/operators';
import { ApplicationConfigService } from 'app/core/config/application-config.service';
import { createRequestOption } from 'app/core/request/request-util';
import { IReferenceDetails, NewReferenceDetails } from '../reference-details.model';

export type PartialUpdateReferenceDetails = Partial<IReferenceDetails> & Pick<IReferenceDetails, 'id'>;

type RestOf<T extends IReferenceDetails | NewReferenceDetails> = Omit<
  T,
  'dateDebutUtilisation' | 'dateFinUtilisation' | 'modificationDate'
> & {
  dateDebutUtilisation?: string | null;
  dateFinUtilisation?: string | null;
  modificationDate?: string | null;
};

export type RestReferenceDetails = RestOf<IReferenceDetails>;

export type NewRestReferenceDetails = RestOf<NewReferenceDetails>;

export type PartialUpdateRestReferenceDetails = RestOf<PartialUpdateReferenceDetails>;

export type EntityResponseType = HttpResponse<IReferenceDetails>;
export type EntityArrayResponseType = HttpResponse<IReferenceDetails[]>;

@Injectable({ providedIn: 'root' })
export class ReferenceDetailsService {
  protected resourceUrl = this.applicationConfigService.getEndpointFor('api/reference-details');

  constructor(protected http: HttpClient, protected applicationConfigService: ApplicationConfigService) {}

  create(referenceDetails: NewReferenceDetails): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(referenceDetails);
    return this.http
      .post<RestReferenceDetails>(this.resourceUrl, copy, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  update(referenceDetails: IReferenceDetails): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(referenceDetails);
    return this.http
      .put<RestReferenceDetails>(`${this.resourceUrl}/${this.getReferenceDetailsIdentifier(referenceDetails)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  partialUpdate(referenceDetails: PartialUpdateReferenceDetails): Observable<EntityResponseType> {
    const copy = this.convertDateFromClient(referenceDetails);
    return this.http
      .patch<RestReferenceDetails>(`${this.resourceUrl}/${this.getReferenceDetailsIdentifier(referenceDetails)}`, copy, {
        observe: 'response',
      })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  find(id: number): Observable<EntityResponseType> {
    return this.http
      .get<RestReferenceDetails>(`${this.resourceUrl}/${id}`, { observe: 'response' })
      .pipe(map(res => this.convertResponseFromServer(res)));
  }

  query(req?: any): Observable<EntityArrayResponseType> {
    const options = createRequestOption(req);
    return this.http
      .get<RestReferenceDetails[]>(this.resourceUrl, { params: options, observe: 'response' })
      .pipe(map(res => this.convertResponseArrayFromServer(res)));
  }

  delete(id: number): Observable<HttpResponse<{}>> {
    return this.http.delete(`${this.resourceUrl}/${id}`, { observe: 'response' });
  }

  getReferenceDetailsIdentifier(referenceDetails: Pick<IReferenceDetails, 'id'>): number {
    return referenceDetails.id;
  }

  compareReferenceDetails(o1: Pick<IReferenceDetails, 'id'> | null, o2: Pick<IReferenceDetails, 'id'> | null): boolean {
    return o1 && o2 ? this.getReferenceDetailsIdentifier(o1) === this.getReferenceDetailsIdentifier(o2) : o1 === o2;
  }

  addReferenceDetailsToCollectionIfMissing<Type extends Pick<IReferenceDetails, 'id'>>(
    referenceDetailsCollection: Type[],
    ...referenceDetailsToCheck: (Type | null | undefined)[]
  ): Type[] {
    const referenceDetails: Type[] = referenceDetailsToCheck.filter(isPresent);
    if (referenceDetails.length > 0) {
      const referenceDetailsCollectionIdentifiers = referenceDetailsCollection.map(
        referenceDetailsItem => this.getReferenceDetailsIdentifier(referenceDetailsItem)!
      );
      const referenceDetailsToAdd = referenceDetails.filter(referenceDetailsItem => {
        const referenceDetailsIdentifier = this.getReferenceDetailsIdentifier(referenceDetailsItem);
        if (referenceDetailsCollectionIdentifiers.includes(referenceDetailsIdentifier)) {
          return false;
        }
        referenceDetailsCollectionIdentifiers.push(referenceDetailsIdentifier);
        return true;
      });
      return [...referenceDetailsToAdd, ...referenceDetailsCollection];
    }
    return referenceDetailsCollection;
  }

  protected convertDateFromClient<T extends IReferenceDetails | NewReferenceDetails | PartialUpdateReferenceDetails>(
    referenceDetails: T
  ): RestOf<T> {
    return {
      ...referenceDetails,
      dateDebutUtilisation: referenceDetails.dateDebutUtilisation?.toJSON() ?? null,
      dateFinUtilisation: referenceDetails.dateFinUtilisation?.toJSON() ?? null,
      modificationDate: referenceDetails.modificationDate?.toJSON() ?? null,
    };
  }

  protected convertDateFromServer(restReferenceDetails: RestReferenceDetails): IReferenceDetails {
    return {
      ...restReferenceDetails,
      dateDebutUtilisation: restReferenceDetails.dateDebutUtilisation ? dayjs(restReferenceDetails.dateDebutUtilisation) : undefined,
      dateFinUtilisation: restReferenceDetails.dateFinUtilisation ? dayjs(restReferenceDetails.dateFinUtilisation) : undefined,
      modificationDate: restReferenceDetails.modificationDate ? dayjs(restReferenceDetails.modificationDate) : undefined,
    };
  }

  protected convertResponseFromServer(res: HttpResponse<RestReferenceDetails>): HttpResponse<IReferenceDetails> {
    return res.clone({
      body: res.body ? this.convertDateFromServer(res.body) : null,
    });
  }

  protected convertResponseArrayFromServer(res: HttpResponse<RestReferenceDetails[]>): HttpResponse<IReferenceDetails[]> {
    return res.clone({
      body: res.body ? res.body.map(item => this.convertDateFromServer(item)) : null,
    });
  }
}
