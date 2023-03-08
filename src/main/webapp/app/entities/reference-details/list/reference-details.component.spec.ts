import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpHeaders, HttpResponse } from '@angular/common/http';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { ActivatedRoute } from '@angular/router';
import { RouterTestingModule } from '@angular/router/testing';
import { of } from 'rxjs';

import { ReferenceDetailsService } from '../service/reference-details.service';

import { ReferenceDetailsComponent } from './reference-details.component';

describe('ReferenceDetails Management Component', () => {
  let comp: ReferenceDetailsComponent;
  let fixture: ComponentFixture<ReferenceDetailsComponent>;
  let service: ReferenceDetailsService;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [
        RouterTestingModule.withRoutes([{ path: 'reference-details', component: ReferenceDetailsComponent }]),
        HttpClientTestingModule,
      ],
      declarations: [ReferenceDetailsComponent],
      providers: [
        {
          provide: ActivatedRoute,
          useValue: {
            data: of({
              defaultSort: 'id,asc',
            }),
            queryParamMap: of(
              jest.requireActual('@angular/router').convertToParamMap({
                page: '1',
                size: '1',
                sort: 'id,desc',
              })
            ),
            snapshot: { queryParams: {} },
          },
        },
      ],
    })
      .overrideTemplate(ReferenceDetailsComponent, '')
      .compileComponents();

    fixture = TestBed.createComponent(ReferenceDetailsComponent);
    comp = fixture.componentInstance;
    service = TestBed.inject(ReferenceDetailsService);

    const headers = new HttpHeaders();
    jest.spyOn(service, 'query').mockReturnValue(
      of(
        new HttpResponse({
          body: [{ id: 123 }],
          headers,
        })
      )
    );
  });

  it('Should call load all on init', () => {
    // WHEN
    comp.ngOnInit();

    // THEN
    expect(service.query).toHaveBeenCalled();
    expect(comp.referenceDetails?.[0]).toEqual(expect.objectContaining({ id: 123 }));
  });

  describe('trackId', () => {
    it('Should forward to referenceDetailsService', () => {
      const entity = { id: 123 };
      jest.spyOn(service, 'getReferenceDetailsIdentifier');
      const id = comp.trackId(0, entity);
      expect(service.getReferenceDetailsIdentifier).toHaveBeenCalledWith(entity);
      expect(id).toBe(entity.id);
    });
  });
});
