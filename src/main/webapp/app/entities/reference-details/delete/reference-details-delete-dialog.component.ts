import { Component } from '@angular/core';
import { NgbActiveModal } from '@ng-bootstrap/ng-bootstrap';

import { IReferenceDetails } from '../reference-details.model';
import { ReferenceDetailsService } from '../service/reference-details.service';
import { ITEM_DELETED_EVENT } from 'app/config/navigation.constants';

@Component({
  templateUrl: './reference-details-delete-dialog.component.html',
})
export class ReferenceDetailsDeleteDialogComponent {
  referenceDetails?: IReferenceDetails;

  constructor(protected referenceDetailsService: ReferenceDetailsService, protected activeModal: NgbActiveModal) {}

  cancel(): void {
    this.activeModal.dismiss();
  }

  confirmDelete(id: number): void {
    this.referenceDetailsService.delete(id).subscribe(() => {
      this.activeModal.close(ITEM_DELETED_EVENT);
    });
  }
}
