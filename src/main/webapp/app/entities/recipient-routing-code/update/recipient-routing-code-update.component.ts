import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { RecipientRoutingCodeFormService, RecipientRoutingCodeFormGroup } from './recipient-routing-code-form.service';
import { IRecipientRoutingCode } from '../recipient-routing-code.model';
import { RecipientRoutingCodeService } from '../service/recipient-routing-code.service';
import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';
import { RecipientSiretService } from 'app/entities/recipient-siret/service/recipient-siret.service';

@Component({
  selector: 'jhi-recipient-routing-code-update',
  templateUrl: './recipient-routing-code-update.component.html',
})
export class RecipientRoutingCodeUpdateComponent implements OnInit {
  isSaving = false;
  recipientRoutingCode: IRecipientRoutingCode | null = null;

  recipientSiretsSharedCollection: IRecipientSiret[] = [];

  editForm: RecipientRoutingCodeFormGroup = this.recipientRoutingCodeFormService.createRecipientRoutingCodeFormGroup();

  constructor(
    protected recipientRoutingCodeService: RecipientRoutingCodeService,
    protected recipientRoutingCodeFormService: RecipientRoutingCodeFormService,
    protected recipientSiretService: RecipientSiretService,
    protected activatedRoute: ActivatedRoute
  ) {}

  compareRecipientSiret = (o1: IRecipientSiret | null, o2: IRecipientSiret | null): boolean =>
    this.recipientSiretService.compareRecipientSiret(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientRoutingCode }) => {
      this.recipientRoutingCode = recipientRoutingCode;
      if (recipientRoutingCode) {
        this.updateForm(recipientRoutingCode);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const recipientRoutingCode = this.recipientRoutingCodeFormService.getRecipientRoutingCode(this.editForm);
    if (recipientRoutingCode.id !== null) {
      this.subscribeToSaveResponse(this.recipientRoutingCodeService.update(recipientRoutingCode));
    } else {
      this.subscribeToSaveResponse(this.recipientRoutingCodeService.create(recipientRoutingCode));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IRecipientRoutingCode>>): void {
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

  protected updateForm(recipientRoutingCode: IRecipientRoutingCode): void {
    this.recipientRoutingCode = recipientRoutingCode;
    this.recipientRoutingCodeFormService.resetForm(this.editForm, recipientRoutingCode);

    this.recipientSiretsSharedCollection = this.recipientSiretService.addRecipientSiretToCollectionIfMissing<IRecipientSiret>(
      this.recipientSiretsSharedCollection,
      recipientRoutingCode.recipientSiret
    );
  }

  protected loadRelationshipsOptions(): void {
    this.recipientSiretService
      .query()
      .pipe(map((res: HttpResponse<IRecipientSiret[]>) => res.body ?? []))
      .pipe(
        map((recipientSirets: IRecipientSiret[]) =>
          this.recipientSiretService.addRecipientSiretToCollectionIfMissing<IRecipientSiret>(
            recipientSirets,
            this.recipientRoutingCode?.recipientSiret
          )
        )
      )
      .subscribe((recipientSirets: IRecipientSiret[]) => (this.recipientSiretsSharedCollection = recipientSirets));
  }
}
