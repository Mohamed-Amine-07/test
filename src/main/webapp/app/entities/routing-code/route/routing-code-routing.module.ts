import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { RoutingCodeComponent } from '../list/routing-code.component';
import { RoutingCodeDetailComponent } from '../detail/routing-code-detail.component';
import { RoutingCodeUpdateComponent } from '../update/routing-code-update.component';
import { RoutingCodeRoutingResolveService } from './routing-code-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const routingCodeRoute: Routes = [
  {
    path: '',
    component: RoutingCodeComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: RoutingCodeDetailComponent,
    resolve: {
      routingCode: RoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: RoutingCodeUpdateComponent,
    resolve: {
      routingCode: RoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: RoutingCodeUpdateComponent,
    resolve: {
      routingCode: RoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(routingCodeRoute)],
  exports: [RouterModule],
})
export class RoutingCodeRoutingModule {}
