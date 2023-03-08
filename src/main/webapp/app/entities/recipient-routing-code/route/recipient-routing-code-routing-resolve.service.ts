import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import { RecipientRoutingCodeService } from '../service/recipient-routing-code.service';

@Injectable({ providedIn: 'root' })
export class RecipientRoutingCodeRoutingResolveService implements Resolve<IRecipientRoutingCode | null> {
  constructor(protected service: RecipientRoutingCodeService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IRecipientRoutingCode | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((recipientRoutingCode: HttpResponse<IRecipientRoutingCode>) => {
          if (recipientRoutingCode.body) {
            return of(recipientRoutingCode.body);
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
