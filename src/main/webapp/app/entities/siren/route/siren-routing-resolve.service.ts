import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ISiren } from '../siren.model';
import { SirenService } from '../service/siren.service';

@Injectable({ providedIn: 'root' })
export class SirenRoutingResolveService implements Resolve<ISiren | null> {
  constructor(protected service: SirenService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<ISiren | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((siren: HttpResponse<ISiren>) => {
          if (siren.body) {
            return of(siren.body);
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
