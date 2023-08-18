import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IRoutingCode } from '../routing-code.model';
import { RoutingCodeService } from '../service/routing-code.service';

@Injectable({ providedIn: 'root' })
export class RoutingCodeRoutingResolveService implements Resolve<IRoutingCode | null> {
  constructor(protected service: RoutingCodeService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IRoutingCode | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((routingCode: HttpResponse<IRoutingCode>) => {
          if (routingCode.body) {
            return of(routingCode.body);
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
