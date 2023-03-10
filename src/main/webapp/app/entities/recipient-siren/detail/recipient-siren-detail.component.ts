import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IRecipientSiren } from '../recipient-siren.model';

@Component({
  selector: 'jhi-recipient-siren-detail',
  templateUrl: './recipient-siren-detail.component.html',
})
export class RecipientSirenDetailComponent implements OnInit {
  recipientSiren: IRecipientSiren | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientSiren }) => {
      this.recipientSiren = recipientSiren;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
