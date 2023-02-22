import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { ReferencesComponent } from './list/references.component';
import { ReferencesDetailComponent } from './detail/references-detail.component';
import { ReferencesUpdateComponent } from './update/references-update.component';
import { ReferencesDeleteDialogComponent } from './delete/references-delete-dialog.component';
import { ReferencesRoutingModule } from './route/references-routing.module';
import { DatepickerModule } from 'ng2-datepicker';

@NgModule({
  imports: [SharedModule, ReferencesRoutingModule, DatepickerModule],
  declarations: [ReferencesComponent, ReferencesDetailComponent, ReferencesUpdateComponent, ReferencesDeleteDialogComponent],
})
export class ReferencesModule {}
