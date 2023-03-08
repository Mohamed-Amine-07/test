import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IRecipientSiren } from '../recipient-siren.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../recipient-siren.test-samples';

import { RecipientSirenService, RestRecipientSiren } from './recipient-siren.service';

const requireRestSample: RestRecipientSiren = {
  ...sampleWithRequiredData,
  modificationDate: sampleWithRequiredData.modificationDate?.toJSON(),
};

describe('RecipientSiren Service', () => {
  let service: RecipientSirenService;
  let httpMock: HttpTestingController;
  let expectedResult: IRecipientSiren | IRecipientSiren[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(RecipientSirenService);
    httpMock = TestBed.inject(HttpTestingController);
  });

  describe('Service methods', () => {
    it('should find an element', () => {
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.find(123).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should create a RecipientSiren', () => {
      // eslint-disable-next-line @typescript-eslint/no-unused-vars
      const recipientSiren = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(recipientSiren).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a RecipientSiren', () => {
      const recipientSiren = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(recipientSiren).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a RecipientSiren', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of RecipientSiren', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a RecipientSiren', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addRecipientSirenToCollectionIfMissing', () => {
      it('should add a RecipientSiren to an empty array', () => {
        const recipientSiren: IRecipientSiren = sampleWithRequiredData;
        expectedResult = service.addRecipientSirenToCollectionIfMissing([], recipientSiren);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(recipientSiren);
      });

      it('should not add a RecipientSiren to an array that contains it', () => {
        const recipientSiren: IRecipientSiren = sampleWithRequiredData;
        const recipientSirenCollection: IRecipientSiren[] = [
          {
            ...recipientSiren,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addRecipientSirenToCollectionIfMissing(recipientSirenCollection, recipientSiren);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a RecipientSiren to an array that doesn't contain it", () => {
        const recipientSiren: IRecipientSiren = sampleWithRequiredData;
        const recipientSirenCollection: IRecipientSiren[] = [sampleWithPartialData];
        expectedResult = service.addRecipientSirenToCollectionIfMissing(recipientSirenCollection, recipientSiren);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recipientSiren);
      });

      it('should add only unique RecipientSiren to an array', () => {
        const recipientSirenArray: IRecipientSiren[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const recipientSirenCollection: IRecipientSiren[] = [sampleWithRequiredData];
        expectedResult = service.addRecipientSirenToCollectionIfMissing(recipientSirenCollection, ...recipientSirenArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const recipientSiren: IRecipientSiren = sampleWithRequiredData;
        const recipientSiren2: IRecipientSiren = sampleWithPartialData;
        expectedResult = service.addRecipientSirenToCollectionIfMissing([], recipientSiren, recipientSiren2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(recipientSiren);
        expect(expectedResult).toContain(recipientSiren2);
      });

      it('should accept null and undefined values', () => {
        const recipientSiren: IRecipientSiren = sampleWithRequiredData;
        expectedResult = service.addRecipientSirenToCollectionIfMissing([], null, recipientSiren, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(recipientSiren);
      });

      it('should return initial array if no RecipientSiren is added', () => {
        const recipientSirenCollection: IRecipientSiren[] = [sampleWithRequiredData];
        expectedResult = service.addRecipientSirenToCollectionIfMissing(recipientSirenCollection, undefined, null);
        expect(expectedResult).toEqual(recipientSirenCollection);
      });
    });

    describe('compareRecipientSiren', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareRecipientSiren(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareRecipientSiren(entity1, entity2);
        const compareResult2 = service.compareRecipientSiren(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareRecipientSiren(entity1, entity2);
        const compareResult2 = service.compareRecipientSiren(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareRecipientSiren(entity1, entity2);
        const compareResult2 = service.compareRecipientSiren(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
