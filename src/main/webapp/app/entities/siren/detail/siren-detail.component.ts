import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';

import { ISiren } from '../siren.model';

@Component({
  selector: 'jhi-siren-detail',
  templateUrl: './siren-detail.component.html',
})
export class SirenDetailComponent implements OnInit {
  siren: ISiren | null = null;

  constructor(protected activatedRoute: ActivatedRoute) {}

  ngOnInit(): void {
    this.activatedRoute.data.subscribe(({ siren }) => {
      this.siren = siren;
    });
  }

  previousState(): void {
    window.history.back();
  }
}
