import { Component } from '@angular/core';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import { RecipientRoutingCodeService } from '../service/recipient-routing-code.service';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';

@Component({
  templateUrl: './recipient-routing-code-delete-dialog.component.html',
})
export class RecipientRoutingCodeDeleteDialogComponent {
  recipientRoutingCode?: IRecipientRoutingCode;

  constructor(protected recipientRoutingCodeService: RecipientRoutingCodeService, protected activeModal: NgbActiveModal) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.recipientRoutingCodeService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
