import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IRoutingCode } from '../routing-code.model';

@Component({
  selector: 'jhi-routing-code-detail',
  templateUrl: './routing-code-detail.component.html',
})
export class RoutingCodeDetailComponent implements OnInit {
  routingCode: IRoutingCode | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ routingCode }) => {
      this.routingCode = routingCode;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
