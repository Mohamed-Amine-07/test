import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize, map } from 'rxjs/operators';

import { RoutingCodeFormService, RoutingCodeFormGroup } from './routing-code-form.service';
import { IRoutingCode } from '../routing-code.model';
import { RoutingCodeService } from '../service/routing-code.service';
import { ISiret } from 'app/entities/siret/siret.model';
import { SiretService } from 'app/entities/siret/service/siret.service';
import { Type } from 'app/entities/enumerations/type.model';

@Component({
  selector: 'jhi-routing-code-update',
  templateUrl: './routing-code-update.component.html',
})
export class RoutingCodeUpdateComponent implements OnInit {
  isSaving = false;
  routingCode: IRoutingCode | null = null;
  typeValues = Object.keys(Type);

  siretsSharedCollection: ISiret[] = [];

  editForm: RoutingCodeFormGroup = this.routingCodeFormService.createRoutingCodeFormGroup();

  constructor(
    protected routingCodeService: RoutingCodeService,
    protected routingCodeFormService: RoutingCodeFormService,
    protected siretService: SiretService,
    protected activatedRoute: ActivatedRoute
  ) {}

  compareSiret = (o1: ISiret | null, o2: ISiret | null): boolean => this.siretService.compareSiret(o1, o2);

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ routingCode }) => {
      this.routingCode = routingCode;
      if (routingCode) {
        this.updateForm(routingCode);
      }

      this.loadRelationshipsOptions();
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const routingCode = this.routingCodeFormService.getRoutingCode(this.editForm);
    if (routingCode.id !== null) {
      this.subscribeToSaveResponse(this.routingCodeService.update(routingCode));
    } else {
      this.subscribeToSaveResponse(this.routingCodeService.create(routingCode));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<IRoutingCode>>): void {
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

  protected updateForm(routingCode: IRoutingCode): void {
    this.routingCode = routingCode;
    this.routingCodeFormService.resetForm(this.editForm, routingCode);

    this.siretsSharedCollection = this.siretService.addSiretToCollectionIfMissing<ISiret>(
      this.siretsSharedCollection,
      routingCode.fkRoutingCodeSiret
    );
  }

  protected loadRelationshipsOptions(): void {
    this.siretService
      .query()
      .pipe(map((res: HttpResponse<ISiret[]>) => res.body ?? []))
      .pipe(
        map((sirets: ISiret[]) => this.siretService.addSiretToCollectionIfMissing<ISiret>(sirets, this.routingCode?.fkRoutingCodeSiret))
      )
      .subscribe((sirets: ISiret[]) => (this.siretsSharedCollection = sirets));
  }
}
