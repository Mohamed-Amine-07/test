import { Component } from '@angular/core';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { IRecipientSiren } from '../recipient-siren.model';
import { RecipientSirenService } from '../service/recipient-siren.service';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';

@Component({
  templateUrl: './recipient-siren-delete-dialog.component.html',
})
export class RecipientSirenDeleteDialogComponent {
  recipientSiren?: IRecipientSiren;

  constructor(protected recipientSirenService: RecipientSirenService, protected activeModal: NgbActiveModal) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.recipientSirenService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
