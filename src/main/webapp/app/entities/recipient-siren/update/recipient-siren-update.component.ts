import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { RecipientSirenFormService, RecipientSirenFormGroup } from './recipient-siren-form.service';
import { IRecipientSiren } from '../recipient-siren.model';
import { RecipientSirenService } from '../service/recipient-siren.service';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

@Component({
  selector: 'jhi-recipient-siren-update',
  templateUrl: './recipient-siren-update.component.html',
})
export class RecipientSirenUpdateComponent implements OnInit {
  isSaving = false;
  recipientSiren: IRecipientSiren | null = null;
  typeEntiteDestinataireValues = Object.keys(TypeEntiteDestinataire);

  editForm: RecipientSirenFormGroup = this.recipientSirenFormService.createRecipientSirenFormGroup();

  constructor(
    protected recipientSirenService: RecipientSirenService,
    protected recipientSirenFormService: RecipientSirenFormService,
    protected activatedRoute: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientSiren }) => {
      this.recipientSiren = recipientSiren;
      if (recipientSiren) {
        this.updateForm(recipientSiren);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const recipientSiren = this.recipientSirenFormService.getRecipientSiren(this.editForm);
    if (recipientSiren.id !== null) {
      this.subscribeToSaveResponse(this.recipientSirenService.update(recipientSiren));
    } else {
      this.subscribeToSaveResponse(this.recipientSirenService.create(recipientSiren));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IRecipientSiren>>): void {
    result.pipe(finalize(() => this.onSaveFinalize())).subscribe({
      next: () => this.onSaveSuccess(),
      error: () => this.onSaveError(),
    });
  }

  protected onSaveSuccess(): void {
    this.previousState();
  }

  protected onSaveError(): void {
    // Api for inheritance.
  }

  protected onSaveFinalize(): void {
    this.isSaving = false;
  }

  protected updateForm(recipientSiren: IRecipientSiren): void {
    this.recipientSiren = recipientSiren;
    this.recipientSirenFormService.resetForm(this.editForm, recipientSiren);
  }
}
