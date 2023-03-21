import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { RecipientSiretFormService, RecipientSiretFormGroup } from './recipient-siret-form.service';
import { IRecipientSiret } from '../recipient-siret.model';
import { RecipientSiretService } from '../service/recipient-siret.service';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { RecipientSirenService } from 'app/entities/recipient-siren/service/recipient-siren.service';
import { Type } from 'app/entities/enumerations/type.model';

@Component({
  selector: 'jhi-recipient-siret-update',
  templateUrl: './recipient-siret-update.component.html',
})
export class RecipientSiretUpdateComponent implements OnInit {
  isSaving = false;
  recipientSiret: IRecipientSiret | null = null;
  typeValues = Object.keys(Type);

  recipientSirensSharedCollection: IRecipientSiren[] = [];

  editForm: RecipientSiretFormGroup = this.recipientSiretFormService.createRecipientSiretFormGroup();

  constructor(
    protected recipientSiretService: RecipientSiretService,
    protected recipientSiretFormService: RecipientSiretFormService,
    protected recipientSirenService: RecipientSirenService,
    protected activatedRoute: ActivatedRoute
  ) {}

  compareRecipientSiren = (o1: IRecipientSiren | null, o2: IRecipientSiren | null): boolean =>
    this.recipientSirenService.compareRecipientSiren(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientSiret }) => {
      this.recipientSiret = recipientSiret;
      if (recipientSiret) {
        this.updateForm(recipientSiret);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const recipientSiret = this.recipientSiretFormService.getRecipientSiret(this.editForm);
    if (recipientSiret.id !== null) {
      this.subscribeToSaveResponse(this.recipientSiretService.update(recipientSiret));
    } else {
      this.subscribeToSaveResponse(this.recipientSiretService.create(recipientSiret));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IRecipientSiret>>): void {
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

  protected updateForm(recipientSiret: IRecipientSiret): void {
    this.recipientSiret = recipientSiret;
    this.recipientSiretFormService.resetForm(this.editForm, recipientSiret);

    this.recipientSirensSharedCollection = this.recipientSirenService.addRecipientSirenToCollectionIfMissing<IRecipientSiren>(
      this.recipientSirensSharedCollection,
      recipientSiret.recipientSiren
    );
  }

  protected loadRelationshipsOptions(): void {
    this.recipientSirenService
      .query()
      .pipe(map((res: HttpResponse<IRecipientSiren[]>) => res.body ?? []))
      .pipe(
        map((recipientSirens: IRecipientSiren[]) =>
          this.recipientSirenService.addRecipientSirenToCollectionIfMissing<IRecipientSiren>(
            recipientSirens,
            this.recipientSiret?.recipientSiren
          )
        )
      )
      .subscribe((recipientSirens: IRecipientSiren[]) => (this.recipientSirensSharedCollection = recipientSirens));
  }
}
