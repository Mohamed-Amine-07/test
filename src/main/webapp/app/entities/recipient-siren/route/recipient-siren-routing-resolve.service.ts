import { Injectable } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { Resolve, ActivatedRouteSnapshot, Router } from '@angular/router';
import { Observable, of, EMPTY } from 'rxjs';
import { mergeMap } from 'rxjs/operators';

import { IRecipientSiren } from '../recipient-siren.model';
import { RecipientSirenService } from '../service/recipient-siren.service';

@Injectable({ providedIn: 'root' })
export class RecipientSirenRoutingResolveService implements Resolve<IRecipientSiren | null> {
  constructor(protected service: RecipientSirenService, protected router: Router) {}

  resolve(route: ActivatedRouteSnapshot): Observable<IRecipientSiren | null | never> {
    const id = route.params['id'];
    if (id) {
      return this.service.find(id).pipe(
        mergeMap((recipientSiren: HttpResponse<IRecipientSiren>) => {
          if (recipientSiren.body) {
            return of(recipientSiren.body);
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
