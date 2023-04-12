import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IRecipientRoutingCode } from '../recipient-routing-code.model';

@Component({
  selector: 'jhi-recipient-routing-code-detail',
  templateUrl: './recipient-routing-code-detail.component.html',
})
export class RecipientRoutingCodeDetailComponent implements OnInit {
  recipientRoutingCode: IRecipientRoutingCode | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ recipientRoutingCode }) => {
      this.recipientRoutingCode = recipientRoutingCode;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
