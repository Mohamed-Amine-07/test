import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { SiretComponent } from '../list/siret.component';
import { SiretDetailComponent } from '../detail/siret-detail.component';
import { SiretUpdateComponent } from '../update/siret-update.component';
import { SiretRoutingResolveService } from './siret-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const siretRoute: Routes = [
  {
    path: '',
    component: SiretComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: SiretDetailComponent,
    resolve: {
      siret: SiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: SiretUpdateComponent,
    resolve: {
      siret: SiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: SiretUpdateComponent,
    resolve: {
      siret: SiretRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(siretRoute)],
  exports: [RouterModule],
})
export class SiretRoutingModule {}
