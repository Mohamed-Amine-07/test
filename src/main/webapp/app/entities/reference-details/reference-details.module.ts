import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { ReferenceDetailsComponent } from './list/reference-details.component';
import { ReferenceDetailsDetailComponent } from './detail/reference-details-detail.component';
import { ReferenceDetailsUpdateComponent } from './update/reference-details-update.component';
import { ReferenceDetailsDeleteDialogComponent } from './delete/reference-details-delete-dialog.component';
import { ReferenceDetailsRoutingModule } from './route/reference-details-routing.module';

@NgModule({
  imports: [SharedModule, ReferenceDetailsRoutingModule],
  declarations: [
    ReferenceDetailsComponent,
    ReferenceDetailsDetailComponent,
    ReferenceDetailsUpdateComponent,
    ReferenceDetailsDeleteDialogComponent,
  ],
})
export class ReferenceDetailsModule {}
