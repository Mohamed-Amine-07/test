import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { IReferenceDetails } from '../reference-details.model';

@Component({
  selector: 'jhi-reference-details-detail',
  templateUrl: './reference-details-detail.component.html',
})
export class ReferenceDetailsDetailComponent implements OnInit {
  referenceDetails: IReferenceDetails | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ referenceDetails }) => {
      this.referenceDetails = referenceDetails;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
