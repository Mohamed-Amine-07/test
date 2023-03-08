import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { RecipientRoutingCodeComponent } from './list/recipient-routing-code.component';
import { RecipientRoutingCodeDetailComponent } from './detail/recipient-routing-code-detail.component';
import { RecipientRoutingCodeUpdateComponent } from './update/recipient-routing-code-update.component';
import { RecipientRoutingCodeDeleteDialogComponent } from './delete/recipient-routing-code-delete-dialog.component';
import { RecipientRoutingCodeRoutingModule } from './route/recipient-routing-code-routing.module';

@NgModule({
  imports: [SharedModule, RecipientRoutingCodeRoutingModule],
  declarations: [
    RecipientRoutingCodeComponent,
    RecipientRoutingCodeDetailComponent,
    RecipientRoutingCodeUpdateComponent,
    RecipientRoutingCodeDeleteDialogComponent,
  ],
})
export class RecipientRoutingCodeModule {}
