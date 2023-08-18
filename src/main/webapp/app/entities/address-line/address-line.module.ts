import { NgModule } from '@angular/core';
import { SharedModule } from 'app/shared/shared.module';
import { AddressLineComponent } from './list/address-line.component';
import { AddressLineDetailComponent } from './detail/address-line-detail.component';
import { AddressLineUpdateComponent } from './update/address-line-update.component';
import { AddressLineDeleteDialogComponent } from './delete/address-line-delete-dialog.component';
import { AddressLineRoutingModule } from './route/address-line-routing.module';

@NgModule({
  imports: [SharedModule, AddressLineRoutingModule],
  declarations: [AddressLineComponent, AddressLineDetailComponent, AddressLineUpdateComponent, AddressLineDeleteDialogComponent],
})
export class AddressLineModule {}
