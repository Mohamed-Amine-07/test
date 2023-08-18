import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IAddressLine } from '../address-line.model';

@Component({
  selector: 'jhi-address-line-detail',
  templateUrl: './address-line-detail.component.html',
})
export class AddressLineDetailComponent implements OnInit {
  addressLine: IAddressLine | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ addressLine }) => {
      this.addressLine = addressLine;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
