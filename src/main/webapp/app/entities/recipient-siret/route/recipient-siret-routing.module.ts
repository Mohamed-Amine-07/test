import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { RecipientSiretComponent } from '../list/recipient-siret.component';
import { RecipientSiretDetailComponent } from '../detail/recipient-siret-detail.component';
import { RecipientSiretUpdateComponent } from '../update/recipient-siret-update.component';
import { RecipientSiretRoutingResolveService } from './recipient-siret-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const recipientSiretRoute: Routes = [
  {
    path: '',
    component: RecipientSiretComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: RecipientSiretDetailComponent,
    resolve: {
      recipientSiret: RecipientSiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: RecipientSiretUpdateComponent,
    resolve: {
      recipientSiret: RecipientSiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: RecipientSiretUpdateComponent,
    resolve: {
      recipientSiret: RecipientSiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(recipientSiretRoute)],
  exports: [RouterModule],
})
export class RecipientSiretRoutingModule {}
