import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { ReferenceDetailsComponent } from '../list/reference-details.component';
import { ReferenceDetailsDetailComponent } from '../detail/reference-details-detail.component';
import { ReferenceDetailsUpdateComponent } from '../update/reference-details-update.component';
import { ReferenceDetailsRoutingResolveService } from './reference-details-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const referenceDetailsRoute: Routes = [
  {
    path: '',
    component: ReferenceDetailsComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: ReferenceDetailsDetailComponent,
    resolve: {
      referenceDetails: ReferenceDetailsRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: ReferenceDetailsUpdateComponent,
    resolve: {
      referenceDetails: ReferenceDetailsRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: ReferenceDetailsUpdateComponent,
    resolve: {
      referenceDetails: ReferenceDetailsRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(referenceDetailsRoute)],
  exports: [RouterModule],
})
export class ReferenceDetailsRoutingModule {}
