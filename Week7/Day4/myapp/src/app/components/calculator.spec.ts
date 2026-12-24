import { Calculator } from './calculator';

describe('Calculator', () => {
  let calculator: Calculator;

  beforeEach(() => {
    calculator = new Calculator();
  });

  it('should add two numbers correctly', () => {
    expect(calculator.add(2, 3)).toBe(5);
  });

  it('should subtract two numbers correctly', () => {
    expect(calculator.subtract(7, 4)).toBe(3);
  });

  it('should multiply two numbers correctly', () => {
    expect(calculator.multiply(3, 4)).toBe(12);
  });

  it('should divide two numbers correctly', () => {
    expect(calculator.divide(8, 2)).toBe(4);
  });

  it('should throw when dividing by zero', () => {
    expect(() => calculator.divide(8, 0)).toThrow(
      'Cannot divide by zero',
    );
  });
});
