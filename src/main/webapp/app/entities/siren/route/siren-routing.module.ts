import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { SirenComponent } from '../list/siren.component';
import { SirenDetailComponent } from '../detail/siren-detail.component';
import { SirenUpdateComponent } from '../update/siren-update.component';
import { SirenRoutingResolveService } from './siren-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const sirenRoute: Routes = [
  {
    path: '',
    component: SirenComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: SirenDetailComponent,
    resolve: {
      siren: SirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: SirenUpdateComponent,
    resolve: {
      siren: SirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: SirenUpdateComponent,
    resolve: {
      siren: SirenRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(sirenRoute)],
  exports: [RouterModule],
})
export class SirenRoutingModule {}
