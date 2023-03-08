import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { RecipientSirenComponent } from '../list/recipient-siren.component';
import { RecipientSirenDetailComponent } from '../detail/recipient-siren-detail.component';
import { RecipientSirenUpdateComponent } from '../update/recipient-siren-update.component';
import { RecipientSirenRoutingResolveService } from './recipient-siren-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const recipientSirenRoute: Routes = [
  {
    path: '',
    component: RecipientSirenComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: RecipientSirenDetailComponent,
    resolve: {
      recipientSiren: RecipientSirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: RecipientSirenUpdateComponent,
    resolve: {
      recipientSiren: RecipientSirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: RecipientSirenUpdateComponent,
    resolve: {
      recipientSiren: RecipientSirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(recipientSirenRoute)],
  exports: [RouterModule],
})
export class RecipientSirenRoutingModule {}
