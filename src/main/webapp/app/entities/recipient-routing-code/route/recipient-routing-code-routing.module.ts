import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';

import { UserRouteAccessService } from 'app/core/auth/user-route-access.service';
import { RecipientRoutingCodeComponent } from '../list/recipient-routing-code.component';
import { RecipientRoutingCodeDetailComponent } from '../detail/recipient-routing-code-detail.component';
import { RecipientRoutingCodeUpdateComponent } from '../update/recipient-routing-code-update.component';
import { RecipientRoutingCodeRoutingResolveService } from './recipient-routing-code-routing-resolve.service';
import { ASC } from 'app/config/navigation.constants';

const recipientRoutingCodeRoute: Routes = [
  {
    path: '',
    component: RecipientRoutingCodeComponent,
    data: {
      defaultSort: 'id,' + ASC,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/view',
    component: RecipientRoutingCodeDetailComponent,
    resolve: {
      recipientRoutingCode: RecipientRoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: 'new',
    component: RecipientRoutingCodeUpdateComponent,
    resolve: {
      recipientRoutingCode: RecipientRoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
  {
    path: ':id/edit',
    component: RecipientRoutingCodeUpdateComponent,
    resolve: {
      recipientRoutingCode: RecipientRoutingCodeRoutingResolveService,
    },
    canActivate: [UserRouteAccessService],
  },
];

@NgModule({
  imports: [RouterModule.forChild(recipientRoutingCodeRoute)],
  exports: [RouterModule],
})
export class RecipientRoutingCodeRoutingModule {}
