import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IRecipientSiret } from '../recipient-siret.model';
import { RecipientSiretService } from '../service/recipient-siret.service';

@Injectable({ providedIn: 'root' })
export class RecipientSiretRoutingResolveService implements Resolve<IRecipientSiret | null> {
  constructor(protected service: RecipientSiretService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IRecipientSiret | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((recipientSiret: HttpResponse<IRecipientSiret>) => {
          if (recipientSiret.body) {
            return of(recipientSiret.body);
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
