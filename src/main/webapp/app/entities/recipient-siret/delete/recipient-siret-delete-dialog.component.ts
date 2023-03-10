import { Component } from '@angular/core';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { IRecipientSiret } from '../recipient-siret.model';
import { RecipientSiretService } from '../service/recipient-siret.service';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';

@Component({
  templateUrl: './recipient-siret-delete-dialog.component.html',
})
export class RecipientSiretDeleteDialogComponent {
  recipientSiret?: IRecipientSiret;

  constructor(protected recipientSiretService: RecipientSiretService, protected activeModal: NgbActiveModal) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.recipientSiretService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
