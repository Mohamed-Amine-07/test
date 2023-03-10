import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IReferenceDetails } from '../reference-details.model';
import { ReferenceDetailsService } from '../service/reference-details.service';

@Injectable({ providedIn: 'root' })
export class ReferenceDetailsRoutingResolveService implements Resolve<IReferenceDetails | null> {
  constructor(protected service: ReferenceDetailsService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IReferenceDetails | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((referenceDetails: HttpResponse<IReferenceDetails>) => {
          if (referenceDetails.body) {
            return of(referenceDetails.body);
          } else {
            this.router.navigate(['404']);
            return EMPTY;
          }
        })
      );
    }
    return of(null);
  }
}
