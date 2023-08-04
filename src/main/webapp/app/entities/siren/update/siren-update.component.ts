import { Component, OnInit } from '@angular/core';
import { HttpResponse } from '@angular/common/http';
import { ActivatedRoute } from '@angular/router';
import { Observable } from 'rxjs';
import { finalize } from 'rxjs/operators';

import { SirenFormService, SirenFormGroup } from './siren-form.service';
import { ISiren } from '../siren.model';
import { SirenService } from '../service/siren.service';
import { TypeEntiteDestinataire } from 'app/entities/enumerations/type-entite-destinataire.model';

@Component({
  selector: 'jhi-siren-update',
  templateUrl: './siren-update.component.html',
})
export class SirenUpdateComponent implements OnInit {
  isSaving = false;
  siren: ISiren | null = null;
  typeEntiteDestinataireValues = Object.keys(TypeEntiteDestinataire);

  editForm: SirenFormGroup = this.sirenFormService.createSirenFormGroup();

  constructor(
    protected sirenService: SirenService,
    protected sirenFormService: SirenFormService,
    protected activatedRoute: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ siren }) => {
      this.siren = siren;
      if (siren) {
        this.updateForm(siren);
      }
    });
  }

  previousState(): void {
    window.history.back();
  }

  save(): void {
    this.isSaving = true;
    const siren = this.sirenFormService.getSiren(this.editForm);
    if (siren.id !== null) {
      this.subscribeToSaveResponse(this.sirenService.update(siren));
    } else {
      this.subscribeToSaveResponse(this.sirenService.create(siren));
    }
  }

  protected subscribeToSaveResponse(result: Observable<HttpResponse<ISiren>>): void {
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

  protected updateForm(siren: ISiren): void {
    this.siren = siren;
    this.sirenFormService.resetForm(this.editForm, siren);
  }
}
