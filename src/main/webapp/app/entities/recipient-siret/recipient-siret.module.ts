import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { RecipientSiretComponent } from './list/recipient-siret.component';
import { RecipientSiretDetailComponent } from './detail/recipient-siret-detail.component';
import { RecipientSiretUpdateComponent } from './update/recipient-siret-update.component';
import { RecipientSiretDeleteDialogComponent } from './delete/recipient-siret-delete-dialog.component';
import { RecipientSiretRoutingModule } from './route/recipient-siret-routing.module';

@NgModule({
  imports: [SharedModule, RecipientSiretRoutingModule],
  declarations: [
    RecipientSiretComponent,
    RecipientSiretDetailComponent,
    RecipientSiretUpdateComponent,
    RecipientSiretDeleteDialogComponent,
  ],
})
export class RecipientSiretModule {}
