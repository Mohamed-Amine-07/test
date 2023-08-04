import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ISiret } from '../siret.model';

@Component({
  selector: 'jhi-siret-detail',
  templateUrl: './siret-detail.component.html',
})
export class SiretDetailComponent implements OnInit {
  siret: ISiret | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ siret }) => {
      this.siret = siret;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
