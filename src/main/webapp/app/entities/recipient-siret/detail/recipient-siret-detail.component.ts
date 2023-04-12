import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IRecipientSiret } from '../recipient-siret.model';

@Component({
  selector: 'jhi-recipient-siret-detail',
  templateUrl: './recipient-siret-detail.component.html',
})
export class RecipientSiretDetailComponent implements OnInit {
  recipientSiret: IRecipientSiret | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientSiret }) => {
      this.recipientSiret = recipientSiret;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
