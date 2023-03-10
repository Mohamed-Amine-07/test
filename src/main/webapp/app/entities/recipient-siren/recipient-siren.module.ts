import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { RecipientSirenComponent } from './list/recipient-siren.component';
import { RecipientSirenDetailComponent } from './detail/recipient-siren-detail.component';
import { RecipientSirenUpdateComponent } from './update/recipient-siren-update.component';
import { RecipientSirenDeleteDialogComponent } from './delete/recipient-siren-delete-dialog.component';
import { RecipientSirenRoutingModule } from './route/recipient-siren-routing.module';

@NgModule({
  imports: [SharedModule, RecipientSirenRoutingModule],
  declarations: [
    RecipientSirenComponent,
    RecipientSirenDetailComponent,
    RecipientSirenUpdateComponent,
    RecipientSirenDeleteDialogComponent,
  ],
})
export class RecipientSirenModule {}
