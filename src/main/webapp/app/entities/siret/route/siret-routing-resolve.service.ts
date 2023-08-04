import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { ISiret } from '../siret.model';
import { SiretService } from '../service/siret.service';

@Injectable({ providedIn: 'root' })
export class SiretRoutingResolveService implements Resolve<ISiret | null> {
  constructor(protected service: SiretService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<ISiret | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((siret: HttpResponse<ISiret>) => {
          if (siret.body) {
            return of(siret.body);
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
