import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { SirenComponent } from './list/siren.component';
import { SirenDetailComponent } from './detail/siren-detail.component';
import { SirenUpdateComponent } from './update/siren-update.component';
import { SirenDeleteDialogComponent } from './delete/siren-delete-dialog.component';
import { SirenRoutingModule } from './route/siren-routing.module';

@NgModule({
  imports: [SharedModule, SirenRoutingModule],
  declarations: [SirenComponent, SirenDetailComponent, SirenUpdateComponent, SirenDeleteDialogComponent],
})
export class SirenModule {}
