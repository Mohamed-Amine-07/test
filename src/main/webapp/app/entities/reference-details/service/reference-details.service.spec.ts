import { TestBed } from '@angular/core/testing';
import { HttpClientTestingModule, HttpTestingController } from '@angular/common/http/testing';

import { IReferenceDetails } from '../reference-details.model';
import { sampleWithRequiredData, sampleWithNewData, sampleWithPartialData, sampleWithFullData } from '../reference-details.test-samples';

import { ReferenceDetailsService, RestReferenceDetails } from './reference-details.service';

const requireRestSample: RestReferenceDetails = {
  ...sampleWithRequiredData,
  dateDebutUtilisation: sampleWithRequiredData.dateDebutUtilisation?.toJSON(),
  dateFinUtilisation: sampleWithRequiredData.dateFinUtilisation?.toJSON(),
  modificationDate: sampleWithRequiredData.modificationDate?.toJSON(),
};

describe('ReferenceDetails Service', () => {
  let service: ReferenceDetailsService;
  let httpMock: HttpTestingController;
  let expectedResult: IReferenceDetails | IReferenceDetails[] | boolean | null;

  beforeEach(() => {
    TestBed.configureTestingModule({
      imports: [HttpClientTestingModule],
    });
    expectedResult = null;
    service = TestBed.inject(ReferenceDetailsService);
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

    it('should create a ReferenceDetails', () => {
      // eslint-disable-next-line @typescript-eslint/no-unused-vars
      const referenceDetails = { ...sampleWithNewData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.create(referenceDetails).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'POST' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should update a ReferenceDetails', () => {
      const referenceDetails = { ...sampleWithRequiredData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.update(referenceDetails).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PUT' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should partial update a ReferenceDetails', () => {
      const patchObject = { ...sampleWithPartialData };
      const returnedFromService = { ...requireRestSample };
      const expected = { ...sampleWithRequiredData };

      service.partialUpdate(patchObject).subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'PATCH' });
      req.flush(returnedFromService);
      expect(expectedResult).toMatchObject(expected);
    });

    it('should return a list of ReferenceDetails', () => {
      const returnedFromService = { ...requireRestSample };

      const expected = { ...sampleWithRequiredData };

      service.query().subscribe(resp => (expectedResult = resp.body));

      const req = httpMock.expectOne({ method: 'GET' });
      req.flush([returnedFromService]);
      httpMock.verify();
      expect(expectedResult).toMatchObject([expected]);
    });

    it('should delete a ReferenceDetails', () => {
      const expected = true;

      service.delete(123).subscribe(resp => (expectedResult = resp.ok));

      const req = httpMock.expectOne({ method: 'DELETE' });
      req.flush({ status: 200 });
      expect(expectedResult).toBe(expected);
    });

    describe('addReferenceDetailsToCollectionIfMissing', () => {
      it('should add a ReferenceDetails to an empty array', () => {
        const referenceDetails: IReferenceDetails = sampleWithRequiredData;
        expectedResult = service.addReferenceDetailsToCollectionIfMissing([], referenceDetails);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(referenceDetails);
      });

      it('should not add a ReferenceDetails to an array that contains it', () => {
        const referenceDetails: IReferenceDetails = sampleWithRequiredData;
        const referenceDetailsCollection: IReferenceDetails[] = [
          {
            ...referenceDetails,
          },
          sampleWithPartialData,
        ];
        expectedResult = service.addReferenceDetailsToCollectionIfMissing(referenceDetailsCollection, referenceDetails);
        expect(expectedResult).toHaveLength(2);
      });

      it("should add a ReferenceDetails to an array that doesn't contain it", () => {
        const referenceDetails: IReferenceDetails = sampleWithRequiredData;
        const referenceDetailsCollection: IReferenceDetails[] = [sampleWithPartialData];
        expectedResult = service.addReferenceDetailsToCollectionIfMissing(referenceDetailsCollection, referenceDetails);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(referenceDetails);
      });

      it('should add only unique ReferenceDetails to an array', () => {
        const referenceDetailsArray: IReferenceDetails[] = [sampleWithRequiredData, sampleWithPartialData, sampleWithFullData];
        const referenceDetailsCollection: IReferenceDetails[] = [sampleWithRequiredData];
        expectedResult = service.addReferenceDetailsToCollectionIfMissing(referenceDetailsCollection, ...referenceDetailsArray);
        expect(expectedResult).toHaveLength(3);
      });

      it('should accept varargs', () => {
        const referenceDetails: IReferenceDetails = sampleWithRequiredData;
        const referenceDetails2: IReferenceDetails = sampleWithPartialData;
        expectedResult = service.addReferenceDetailsToCollectionIfMissing([], referenceDetails, referenceDetails2);
        expect(expectedResult).toHaveLength(2);
        expect(expectedResult).toContain(referenceDetails);
        expect(expectedResult).toContain(referenceDetails2);
      });

      it('should accept null and undefined values', () => {
        const referenceDetails: IReferenceDetails = sampleWithRequiredData;
        expectedResult = service.addReferenceDetailsToCollectionIfMissing([], null, referenceDetails, undefined);
        expect(expectedResult).toHaveLength(1);
        expect(expectedResult).toContain(referenceDetails);
      });

      it('should return initial array if no ReferenceDetails is added', () => {
        const referenceDetailsCollection: IReferenceDetails[] = [sampleWithRequiredData];
        expectedResult = service.addReferenceDetailsToCollectionIfMissing(referenceDetailsCollection, undefined, null);
        expect(expectedResult).toEqual(referenceDetailsCollection);
      });
    });

    describe('compareReferenceDetails', () => {
      it('Should return true if both entities are null', () => {
        const entity1 = null;
        const entity2 = null;

        const compareResult = service.compareReferenceDetails(entity1, entity2);

        expect(compareResult).toEqual(true);
      });

      it('Should return false if one entity is null', () => {
        const entity1 = { id: 123 };
        const entity2 = null;

        const compareResult1 = service.compareReferenceDetails(entity1, entity2);
        const compareResult2 = service.compareReferenceDetails(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey differs', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 456 };

        const compareResult1 = service.compareReferenceDetails(entity1, entity2);
        const compareResult2 = service.compareReferenceDetails(entity2, entity1);

        expect(compareResult1).toEqual(false);
        expect(compareResult2).toEqual(false);
      });

      it('Should return false if primaryKey matches', () => {
        const entity1 = { id: 123 };
        const entity2 = { id: 123 };

        const compareResult1 = service.compareReferenceDetails(entity1, entity2);
        const compareResult2 = service.compareReferenceDetails(entity2, entity1);

        expect(compareResult1).toEqual(true);
        expect(compareResult2).toEqual(true);
      });
    });
  });

  afterEach(() => {
    httpMock.verify();
  });
});
