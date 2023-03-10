import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { ReferenceDetailsFormService, ReferenceDetailsFormGroup } from './reference-details-form.service';
import { IReferenceDetails } from '../reference-details.model';
import { ReferenceDetailsService } from '../service/reference-details.service';
import { IRecipientRoutingCode } from 'app/entities/recipient-routing-code/recipient-routing-code.model';
import { RecipientRoutingCodeService } from 'app/entities/recipient-routing-code/service/recipient-routing-code.service';
import { IRecipientSiren } from 'app/entities/recipient-siren/recipient-siren.model';
import { RecipientSirenService } from 'app/entities/recipient-siren/service/recipient-siren.service';
import { IRecipientSiret } from 'app/entities/recipient-siret/recipient-siret.model';
import { RecipientSiretService } from 'app/entities/recipient-siret/service/recipient-siret.service';
import { FlagDestinationPdp } from 'app/entities/enumerations/flag-destination-pdp.model';
import { Statut } from 'app/entities/enumerations/statut.model';

@Component({
  selector: 'jhi-reference-details-update',
  templateUrl: './reference-details-update.component.html',
})
export class ReferenceDetailsUpdateComponent implements OnInit {
  isSaving = false;
  referenceDetails: IReferenceDetails | null = null;
  flagDestinationPdpValues = Object.keys(FlagDestinationPdp);
  statutValues = Object.keys(Statut);

  recipientRoutingCodesCollection: IRecipientRoutingCode[] = [];
  recipientSirensSharedCollection: IRecipientSiren[] = [];
  recipientSiretsSharedCollection: IRecipientSiret[] = [];

  editForm: ReferenceDetailsFormGroup = this.referenceDetailsFormService.createReferenceDetailsFormGroup();

  constructor(
    protected referenceDetailsService: ReferenceDetailsService,
    protected referenceDetailsFormService: ReferenceDetailsFormService,
    protected recipientRoutingCodeService: RecipientRoutingCodeService,
    protected recipientSirenService: RecipientSirenService,
    protected recipientSiretService: RecipientSiretService,
    protected activatedRoute: ActivatedRoute
  ) {}

  compareRecipientRoutingCode = (o1: IRecipientRoutingCode | null, o2: IRecipientRoutingCode | null): boolean =>
    this.recipientRoutingCodeService.compareRecipientRoutingCode(o1, o2);

  compareRecipientSiren = (o1: IRecipientSiren | null, o2: IRecipientSiren | null): boolean =>
    this.recipientSirenService.compareRecipientSiren(o1, o2);

  compareRecipientSiret = (o1: IRecipientSiret | null, o2: IRecipientSiret | null): boolean =>
    this.recipientSiretService.compareRecipientSiret(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ referenceDetails }) => {
      this.referenceDetails = referenceDetails;
      if (referenceDetails) {
        this.updateForm(referenceDetails);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const referenceDetails = this.referenceDetailsFormService.getReferenceDetails(this.editForm);
    if (referenceDetails.id !== null) {
      this.subscribeToSaveResponse(this.referenceDetailsService.update(referenceDetails));
    } else {
      this.subscribeToSaveResponse(this.referenceDetailsService.create(referenceDetails));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IReferenceDetails>>): void {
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

  protected updateForm(referenceDetails: IReferenceDetails): void {
    this.referenceDetails = referenceDetails;
    this.referenceDetailsFormService.resetForm(this.editForm, referenceDetails);

    this.recipientRoutingCodesCollection =
      this.recipientRoutingCodeService.addRecipientRoutingCodeToCollectionIfMissing<IRecipientRoutingCode>(
        this.recipientRoutingCodesCollection,
        referenceDetails.recipientRoutingCode
      );
    this.recipientSirensSharedCollection = this.recipientSirenService.addRecipientSirenToCollectionIfMissing<IRecipientSiren>(
      this.recipientSirensSharedCollection,
      referenceDetails.recipientSirenDetails
    );
    this.recipientSiretsSharedCollection = this.recipientSiretService.addRecipientSiretToCollectionIfMissing<IRecipientSiret>(
      this.recipientSiretsSharedCollection,
      referenceDetails.recipientSiretDetails
    );
  }

  protected loadRelationshipsOptions(): void {
    this.recipientRoutingCodeService
      .query({ 'referenceDetailsId.specified': 'false' })
      .pipe(map((res: HttpResponse<IRecipientRoutingCode[]>) => res.body ?? []))
      .pipe(
        map((recipientRoutingCodes: IRecipientRoutingCode[]) =>
          this.recipientRoutingCodeService.addRecipientRoutingCodeToCollectionIfMissing<IRecipientRoutingCode>(
            recipientRoutingCodes,
            this.referenceDetails?.recipientRoutingCode
          )
        )
      )
      .subscribe((recipientRoutingCodes: IRecipientRoutingCode[]) => (this.recipientRoutingCodesCollection = recipientRoutingCodes));

    this.recipientSirenService
      .query()
      .pipe(map((res: HttpResponse<IRecipientSiren[]>) => res.body ?? []))
      .pipe(
        map((recipientSirens: IRecipientSiren[]) =>
          this.recipientSirenService.addRecipientSirenToCollectionIfMissing<IRecipientSiren>(
            recipientSirens,
            this.referenceDetails?.recipientSirenDetails
          )
        )
      )
      .subscribe((recipientSirens: IRecipientSiren[]) => (this.recipientSirensSharedCollection = recipientSirens));

    this.recipientSiretService
      .query()
      .pipe(map((res: HttpResponse<IRecipientSiret[]>) => res.body ?? []))
      .pipe(
        map((recipientSirets: IRecipientSiret[]) =>
          this.recipientSiretService.addRecipientSiretToCollectionIfMissing<IRecipientSiret>(
            recipientSirets,
            this.referenceDetails?.recipientSiretDetails
          )
        )
      )
      .subscribe((recipientSirets: IRecipientSiret[]) => (this.recipientSiretsSharedCollection = recipientSirets));
  }
}
