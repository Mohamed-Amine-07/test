import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { SiretComponent } from './list/siret.component';
import { SiretDetailComponent } from './detail/siret-detail.component';
import { SiretUpdateComponent } from './update/siret-update.component';
import { SiretDeleteDialogComponent } from './delete/siret-delete-dialog.component';
import { SiretRoutingModule } from './route/siret-routing.module';

@NgModule({
  imports: [SharedModule, SiretRoutingModule],
  declarations: [SiretComponent, SiretDetailComponent, SiretUpdateComponent, SiretDeleteDialogComponent],
})
export class SiretModule {}
