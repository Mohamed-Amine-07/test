import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IAddressLine } from '../address-line.model';
import { AddressLineService } from '../service/address-line.service';

@Injectable({ providedIn: 'root' })
export class AddressLineRoutingResolveService implements Resolve<IAddressLine | null> {
  constructor(protected service: AddressLineService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IAddressLine | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((addressLine: HttpResponse<IAddressLine>) => {
          if (addressLine.body) {
            return of(addressLine.body);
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
