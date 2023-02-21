import { Component, OnInit } from '@angular/core';
import { HttpHeaders } from '@angular/common/http';
import { ActivatedRoute, Data, ParamMap, Router } from '@angular/router';
import { combineLatest, filter, Observable, switchMap, tap } from 'rxjs';
import { NgbModal } from '@ng-bootstrap/ng-bootstrap';

import { IReferences } from '../references.model';

import { ITEMS_PER_PAGE } from 'app/config/pagination.constants';
import { ASC, DESC, SORT, ITEM_DELETED_EVENT, DEFAULT_SORT_DATA } from 'app/config/navigation.constants';
import { EntityArrayResponseType, ReferencesService } from '../service/references.service';
import { ReferencesDeleteDialogComponent } from '../delete/references-delete-dialog.component';
import { ParseLinks } from 'app/core/util/parse-links.service';
class filterObject {
  label: string | undefined;
  key: string;
  operation: string;
  value: any;

  type: string;

  constructor(label: string, key: string, operation: string, value: string, type: string) {
    {
      this.label = label;
      this.key = key;
      this.operation = operation;
      this.value = value;
      this.type = type;
    }
  }
}
@Component({
  selector: 'jhi-references',
  templateUrl: './references.component.html',
})
export class ReferencesComponent implements OnInit {
  textType = 'text';
  dateType = 'date';
  references?: IReferences[];
  isLoading = false;

  predicate = 'id';
  ascending = true;

  itemsPerPage = ITEMS_PER_PAGE;
  links: { [key: string]: number } = {
    last: 0,
  };
  page = 1;
  _filtredText: string = '';
  filterArray: filterObject[] = [
    {
      label: 'Code ligne d’adressage',
      key: 'codeLigneAdressage',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: 'Numéro SIREN',
      key: 'numSIREN',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: "Dénomination de l'entreprise",
      key: 'raisonSociale',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: "Type d'entité",
      key: 'typeEntit',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: 'Numéro SIRET',
      key: 'numSIRET',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: 'Code routage',
      key: 'codeRoutage',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: 'Type code routage',
      key: 'typeCodeRoutage',
      value: '',
      operation: 'contains',
      type: this.textType,
    },
    {
      label: 'Date de début validité',
      key: 'dateDebutValidite',
      value: null,
      operation: 'greaterThanOrEqual',
      type: this.dateType,
    },
    {
      label: 'Date de fin validité',
      key: 'dateFinValidite',
      value: null,
      operation: 'lessThanOrEqual',
      type: this.dateType,
    },
  ];

  get filtredText() {
    return this._filtredText;
  }

  set filtredText(value: string) {
    this._filtredText = value;
    this.references = this.filterReferencesById(value);
  }
  constructor(
    protected referencesService: ReferencesService,
    protected activatedRoute: ActivatedRoute,
    public router: Router,
    protected parseLinks: ParseLinks,
    protected modalService: NgbModal
  ) {
    activatedRoute.queryParams.subscribe(p => {
      console.log('---------------------------');
      console.log(p.myQueryParam);
      this.load();
    });
  }

  reset(): void {
    this.page = 1;
    this.references = [];
    this.load();
  }

  loadPage(page: number): void {
    this.page = page;
    this.load();
  }

  trackId = (_index: number, item: IReferences): number => this.referencesService.getReferencesIdentifier(item);
  date = new Date();
  model = new Date();

  ngOnInit(): void {
    this.load();
    //this.filtredReferences=this.references;
  }

  delete(references: IReferences): void {
    const modalRef = this.modalService.open(ReferencesDeleteDialogComponent, { size: 'lg', backdrop: 'static' });
    modalRef.componentInstance.references = references;
    // unsubscribe not needed because closed completes on modal close
    modalRef.closed
      .pipe(
        filter(reason => reason === ITEM_DELETED_EVENT),
        switchMap(() => this.loadFromBackendWithRouteInformations())
      )
      .subscribe({
        next: (res: EntityArrayResponseType) => {
          this.onResponseSuccess(res);
        },
      });
  }

  load(): void {
    this.loadFromBackendWithRouteInformations().subscribe({
      next: (res: EntityArrayResponseType) => {
        this.onResponseSuccess(res);
      },
    });
  }

  navigateToWithComponentValues(): void {
    this.handleNavigation(this.page, this.predicate, this.ascending);
  }

  navigateToPage(page = this.page): void {
    this.handleNavigation(page, this.predicate, this.ascending);
  }

  protected loadFromBackendWithRouteInformations(): Observable<EntityArrayResponseType> {
    console.log(this.predicate);
    return combineLatest([this.activatedRoute.queryParamMap, this.activatedRoute.data]).pipe(
      tap(([params, data]) => this.fillComponentAttributeFromRoute(params, data)),
      switchMap(() => this.queryBackend(this.page, this.predicate, this.filterArray, this.ascending))
    );
  }

  protected fillComponentAttributeFromRoute(params: ParamMap, data: Data): void {
    const sort = (params.get(SORT) ?? data[DEFAULT_SORT_DATA]).split(',');
    this.predicate = sort[0];
    this.ascending = sort[1] === ASC;
  }

  protected onResponseSuccess(response: EntityArrayResponseType): void {
    this.fillComponentAttributesFromResponseHeader(response.headers);
    const dataFromBody = this.fillComponentAttributesFromResponseBody(response.body);
    this.references = dataFromBody;
  }

  protected fillComponentAttributesFromResponseBody(data: IReferences[] | null): IReferences[] {
    const referencesNew = [];
    if (data) {
      for (const d of data) {
        if (referencesNew.map(op => op.id).indexOf(d.id) === -1) {
          referencesNew.push(d);
        }
      }
    }
    return referencesNew;
  }

  protected fillComponentAttributesFromResponseHeader(headers: HttpHeaders): void {
    const linkHeader = headers.get('link');
    if (linkHeader) {
      this.links = this.parseLinks.parse(linkHeader);
    } else {
      this.links = {
        last: 0,
      };
    }
  }

  protected queryBackend(
    page?: number,
    predicate?: string,
    filteredArray?: filterObject[],
    ascending?: boolean
  ): Observable<EntityArrayResponseType> {
    this.isLoading = true;
    const pageToLoad: number = page ?? 1;
    const queryObject: { [k: string]: any } = {
      page: pageToLoad - 1,
      size: this.itemsPerPage,
      sort: this.getSortQueryParam(predicate, ascending),
    };
    for (let filter of this.filterArray) {
      queryObject[filter.key + '.' + filter.operation] = filter.value;
    }
    console.log(queryObject);
    return this.referencesService.query(queryObject).pipe(tap(() => (this.isLoading = false)));
  }

  protected handleNavigation(page = this.page, predicate?: string, ascending?: boolean): void {
    const queryParamsObj = {
      page,
      size: this.itemsPerPage,
      sort: this.getSortQueryParam(predicate, ascending),
    };

    this.router.navigate(['./'], {
      relativeTo: this.activatedRoute,
      queryParams: queryParamsObj,
    });
  }

  protected getSortQueryParam(predicate = this.predicate, ascending = this.ascending): string[] {
    const ascendingQueryParam = ascending ? ASC : DESC;
    if (predicate === '') {
      return [];
    } else {
      return [predicate + ',' + ascendingQueryParam];
    }
  }

  filterReferencesById(filterTerm: string) {
    console.log('in filterReferencesById ++++++++++++');
    this.load();
    if (this.references?.length === 0 || this.filtredText === '') {
      console.log('1111');
      return this.references;
    } else {
      console.log(
        '2222',
        this.references?.filter(reference => {
          return reference.codeLigneAdressage === filterTerm;
        })
      );
      return this.references?.filter(reference => {
        console.log('33333');
        // @ts-ignore
        return reference.codeLigneAdressage.includes(filterTerm);
      });
    }
  }

  filter() {
    for (let filter of this.filterArray) {
      if (filter.type === this.dateType && filter.value !== null) {
        if (filter.operation === 'lessThanOrEqual') {
          filter.value = filter.value.add(1, 'day');
        }
        if (filter.operation === 'greaterThanOrEqual') {
          filter.value = filter.value.add(1, 'day').set(23, 'hour');
        }
      }
    }
    console.log(this.filterArray);
    this.load();
  }
}
