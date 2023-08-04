import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { RoutingCodeComponent } from './list/routing-code.component';
import { RoutingCodeDetailComponent } from './detail/routing-code-detail.component';
import { RoutingCodeUpdateComponent } from './update/routing-code-update.component';
import { RoutingCodeDeleteDialogComponent } from './delete/routing-code-delete-dialog.component';
import { RoutingCodeRoutingModule } from './route/routing-code-routing.module';

@NgModule({
  imports: [SharedModule, RoutingCodeRoutingModule],
  declarations: [RoutingCodeComponent, RoutingCodeDetailComponent, RoutingCodeUpdateComponent, RoutingCodeDeleteDialogComponent],
})
export class RoutingCodeModule {}
