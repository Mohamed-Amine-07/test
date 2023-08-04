import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { AddressLineComponent } from '../list/address-line.component';
import { AddressLineDetailComponent } from '../detail/address-line-detail.component';
import { AddressLineUpdateComponent } from '../update/address-line-update.component';
import { AddressLineRoutingResolveService } from './address-line-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const addressLineRoute: Routes = [
  {
    path: '',
    component: AddressLineComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: AddressLineDetailComponent,
    resolve: {
      addressLine: AddressLineRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: AddressLineUpdateComponent,
    resolve: {
      addressLine: AddressLineRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: AddressLineUpdateComponent,
    resolve: {
      addressLine: AddressLineRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(addressLineRoute)],
  exports: [RouterModule],
})
export class AddressLineRoutingModule {}
